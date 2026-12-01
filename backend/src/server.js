require('dotenv').config();
const express = require('express');
const cors = require('cors');
const morgan = require('morgan');
const { pool, ensureDatabase, DB_NAME} = require('./db');

const librosRoutes = require('./routes/libros')
const sociosRoutes = require('./routes/socios')
const prestamosRoutes = require('./routes/prestamos')
const autoresRoutes = require('./routes/autores')
const categoriasRoutes = require('./routes/categorias')

const app = express();

//creacion de los Middlewares
app.use(cors());
app.use(express.json());
app.use(morgan('dev'));

//Rutas!!!
app.get('/api/health',async(_req,res)=>{
    try {
        await pool.query('SELECT 1 ');
        res.json({ok: true, db: 'conectado'});
    } catch (error) {
        res.status(500).json({ ok: false, db: 'no hay conexion',error:error.message});
    }
})

app.use('/api/libros', librosRoutes);
app.use('/api/socios', sociosRoutes);
app.use('/api/prestamos', prestamosRoutes);
app.use('/api/autores', autoresRoutes);
app.use('/api/categorias', categoriasRoutes);

const PORT = process.env.PORT || 3001;
const server = app.listen(PORT, () => {
    console.log(` Escuchando desde http://localhost:${PORT}`);
    console.log(` revision desde http://localhost:${PORT}/api/health`);
});

server.on('error',(err)=>{
    if(err.code === 'EADDRINUSE'){
        console.error("puerto ocupado en la terminal");
        console.error('Puedes cambiar el puerto desde PORT en el archivo .env');
        process.exit(1);
    }else{
        throw err;
    }

})