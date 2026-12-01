const { Router } = require('express');
const {pool} = require('../db');
const router = Router();

//GEt (api/categorias)
router.get('/', async(_req,res)=>{
    try {
        const [rows] = await pool.query('SELECT * FROM categorias ORDER BY nombre');
        res.json(rows);
    } catch (err) {
        res.status(500).json({ error: err.message});
    }

});

//POST (api/categorias)
router.post('/', async(req,res)=>{
    try {
        const{nombre} = req.body;
        if(!nombre) return res.status(400).json({error: 'El nombre debe ser obligatorio'});
        const [result] = await pool.query('INSERT INTO categorias (nombre) VALUES (?)',[nombre]);
        res.status(201).json({id:result.insertId,mensaje: 'Categoria registrada'});
    } catch (err) {
        if(err.code === 'ER_DUP_ENTRY'){
            return res.status(409).json({error: 'Ya existe esta categoria'});
        }
        res.status(500).json({error: err.message});
    }

});

module.exports = router;
