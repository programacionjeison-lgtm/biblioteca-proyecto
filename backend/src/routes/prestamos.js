const { Router } = require('express');
const {pool} = require('../db');
const router = Router();



router.get('/', async(_req,res)=>{
    try {
       const [rows] = await pool.query(`
            SELECT p.id,p.libro_id,p.socio_id,
            p.fecha_prestamo, p.fecha_devolucion,
            l.titulo AS libro,
            s.nombre AS socio            
            FROM prestamos p 
            JOIN libros l ON l.id = p.libro_id
            JOIN socios s ON s.id = p.socio_id
            ORDER BY p.id DESC
        `);
        res.json(rows);
    } catch (err) {
        res.status(500).json({ error: err.message});
    }

});

router.post('/', async(req,res)=>{
    const conn = await pool.getConnection();
    try {
       const{libro_id,socio_id} = req.body;
       if(!libro_id || !socio_id){
         return res.status(400).json({error: ' se require libro_id y socio_id no pueden estar vacios'});
       }
       await conn.beginTransaction();

       //validamos si el libro esta disponible
       const[libros] = await conn.query('SELECT disponible FROM libros WHERE id = ? FOR UPDATE', [libro_id]);
       if(libros.length === 0){
        await conn.rollback();
        return res.status(404).json({error: 'Libro no encontrado'});
       }
       if(libros[0].disponible !== 1){
        await conn.rollback();
        return res.status(409).json({error: 'Libro no esta disponible'});
       }

       //registro del prestamos
       const[result] = await conn.query(
        'INSERT INTO prestamos (libro_id, socio_id) VALUES (?,?)',
        [libro_id, socio_id]
       );
       //Cambio de estados del libro
       await conn.query('UPDATE libros SET disponible = 0 WHERE id = ?', [libro_id]);
       await conn.commit();
       res.status(201).json({id: result.insertId, mensaje: 'Prestamo registrado'});
       
    } catch (err) {
       await conn.rollback();
       res.status(500).json({error: err.message});
    }finally{
        conn.release();
    }
});

router.put('/:id/devolver', async(req,res)=>{
    const conn = await pool.getConnection();
    try {
        await conn.beginTransaction();
        const[prestamos] = await conn.query('SELECT libro_id FROM prestamos WHERE id = ? AND fecha_devolucion IS NULL',[req.params.id]);
        if(prestamos.length === 0){
            await conn.rollback();
            return res.status(404).json({error: 'Prestamo no encontrado o libro ya devuelto'});
        }
        await conn.query(
            `UPDATE prestamos SET fecha_devolucion = CURRENT_DATE WHERE id= ?`,[req.params.id]         

        );
        await conn.query(
            `UPDATE libros SET disponible = 1 WHERE id = ?`,[prestamos[0].libro_id]         

        );
        await conn.commit();

        res.json({message: 'Prestamo devuelto'});
    } catch (err) {
        await conn.rollback();
        res.status(500).json({error: err.message});

    }finally{
        conn.release();
    }
});

module.exports = router;