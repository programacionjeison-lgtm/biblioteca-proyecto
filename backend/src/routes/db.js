require('dotenv').config();
const mysql = require('mysql2/promise');

const DB_NAME= process.env.DB_NAME || 'biblioteca';

const cfg = {
    host: process.env.DB_HOST || 'localhost',
    port: Number(process.env.DB_PORT || 3306),
    user: process.env.DB_USER || 'root',
    password: process.env.DB_PASSWORD|| '',
    waitForConnections: true,
    connectionLimit: 10,
};

async function ensureDatabasee() {
    const boot = mysql.createPool(cfg);
    try{    
        await boot.query('CREATE DATABASE IF NOT EXISTS `'+DB_NAME+'`CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci ');
    }finally{
        await boot.end();
    }
    
}

const pool = mysql.createPool(Object.assign({},cfg,{database:DB_NAME}));

pool.on('error',(err)=>{
    console.error('Error en MYSQL:', err.code || err.message);


});

module.exports = {pool, ensureDatabase, DB_NAME};