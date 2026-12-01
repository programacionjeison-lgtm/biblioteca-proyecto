const { Router } = require('express');
const {pool} = require('../db');
const router = Router();


//GEt (api/libros)
router.get('/', async(_req,res)=>{
    try {
       const [rows] = await pool.query(`
            SELECT l.id, l.isbn, l.titulo,l.anio_publicacion, l.disponible, 
                l.autor_id,l.categoria_id,a.nombre AS autor,c.nombre AS categoria
            FROM libros l
                JOIN autores a ON a.id = l.autor_id
                JOIN categorias c ON c.id = l.categoria_id
            ORDER BY l.id DESC
        `);
        res.json(rows);
    } catch (err) {
        res.status(500).json({ error: err.message});
    }

});

router.get('/:id', async(req,res)=>{
    try {
        const[rows] = await pool.query('SELECT * FROM libros WHERE id = ?',[req.params.id]);
        if(rows.length === 0) return res.status(404).json({error: 'El libro no esta'});
        res.json(rows[0]);
    } catch (err) {
        res.status(500).json({ error: err.message});
    }

});


router.post('/', async(req,res)=>{
    try {
        const {isbn, titulo, anio_publicacion, autor_id, categoria_id}=req.body;
        if(!isbn || !titulo || !anio_publicacion || !autor_id || !categoria_id){
            return res.status(400).json({ error:  'isbn, titulo, anio_publicacion, autor_id, categoria_id son obligatorios'});
        }   
        const [result] = await pool.query(`
                INSERT INTO libros (isbn, titulo, anio_publicacion, disponible, autor_id, categoria_id) VALUES (?,?,?,1,?,?)
             `,[isbn, titulo, anio_publicacion, disponible, autor_id, categoria_id] );
        res.status(201).json({ id:result.insertId, mensaje: 'Libro Agregado'});

    } catch (err) {
        if(err.code === 'ER_DUP_ENTRY'){
            return res.status(409).json({error: 'Ya existe un libro con este ISBN'});
        }
        res.status(500).json({error: err.message});
    }
});

router.put('/:id', async(req,res)=>{
    try {
        const{titulo,autor_id,categoria_id,disponible} = req.body;
        await pool.query(
            'UPDATE libros SET titulo = ?,autor_id = ?,categoria_id = ?,disponible=? WHERE id = ?',[titulo,autor_id,categoria_id,disponible,req.params.id]

        );
        res.json({mensaje: 'libro actualizado'})
    } catch (err) {
        res.status(500).json({error: err.message});
    }

});

router.delete('/:id', async(req,res) =>{
    try {
        await pool.query('DELETE FROM libros WHERE id = ?',[req.params.id]);
        res.json({mensaje: 'libro eliminado'});
    } catch (err) {   
        if(err.code === 'ER_ROW_IS_REFERENCED_2'){
            return res.status(409).json({ error: 'El libro tiene prestamos resgistrados y no puede eliminarse '});
        }
    res.status(500).json({error: err.message});
        
    }


});

module.exports = router;