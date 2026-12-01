const { Router } = require('express');
const { pool } = require('../db');

const router = Router();


router.get('/', async (_req, res) => {
  try {
    const [rows] = await pool.query('SELECT * FROM autores ORDER BY nombre');
    res.json(rows);
  } catch (err) {
    res.status(500).json({ error: err.message });
  }
});

// POST /api/autores
router.post('/', async (req, res) => {
  try {
    const { nombre, nacionalidad } = req.body;
    if (!nombre) return res.status(400).json({ error: 'El nombre es obligatorio' });
    const [result] = await pool.query(
      'INSERT INTO autores (nombre, nacionalidad) VALUES (?, ?)',
      [nombre, nacionalidad || null]
    );
    res.status(201).json({ id: result.insertId, mensaje: 'Autor registrado' });
  } catch (err) {
    res.status(500).json({ error: err.message });
  }
});

module.exports = router;