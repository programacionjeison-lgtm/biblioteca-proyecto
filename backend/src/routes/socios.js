const { Router } = require('express');
const {pool} = require('../db');
const router = Router();



router.get('/', async(_req,res)=>{
    try {
       const [rows] = await pool.query('SELECT * FROM socios ORDER BY id DESC');
        res.json(rows);
    } catch (err) {
        res.status(500).json({ error: err.message});
    }

});

router.post('/', async(req,res)=>{
    try {
        const {documento,nombre,correo, telefono}=req.body;
        if(!documento||!nombre||!correo){
            return res.status(400).json({ error:  'documento,nombre y correo so obligatorios'});
        }   
        const [result] = await pool.query(`
                INSERT INTO socios (documento,nombre,correo, telefono) VALUES (?,?,?,?)
             `,[documento,nombre,correo, telefono || null] );
        res.status(201).json({ id:result.insertId, mensaje: 'Socio registrado'});

    } catch (err) {
        if(err.code === 'ER_DUP_ENTRY'){
            return res.status(409).json({error: 'Ya existe el socio'});
        }
        res.status(500).json({error: err.message});
    }
});

router.delete('/:id', async(req,res) =>{
    try {
        await pool.query('DELETE FROM socios WHERE id = ?',[req.params.id]);
        res.json({mensaje: 'socio eliminado'});
    } catch (err) {   
        if(err.code === 'ER_ROW_IS_REFERENCED_2'){
            return res.status(409).json({ error: 'El socio tiene prestamos registrados y no puede eliminarse '});
        }
    res.status(500).json({error: err.message});
        
    }


});


module.exports = router;