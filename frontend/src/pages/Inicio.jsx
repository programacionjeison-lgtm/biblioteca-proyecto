import { useEffect, useState } from 'react';
import { Link } from 'react-router-dom';
import { api } from '../api';
import { BookOpen, Users, Repeat2, Database } from 'lucide-react';

export default function Inicio() {
  const [stats, setStats] = useState({ libros: 0, socios: 0, prestamos: 0, activos: 0 });
  const [error, setError] = useState('');

  useEffect(() => {
    async function cargar() {
      try {
        const [libros, socios, prestamos] = await Promise.all([
          api.get('/libros'),
          api.get('/socios'),
          api.get('/prestamos'),
        ]);
        setStats({
          libros: libros.data.length,
          socios: socios.data.length,
          prestamos: prestamos.data.length,
          activos: prestamos.data.filter((p) => !p.fecha_devolucion).length,
        });
      } catch {
        setError('No se pudo conectar con la API. ¿Está corriendo el backend en el puerto 3001?');
      }
    }
    cargar();
  }, []);

  const cards = [
    { label: 'Libros en catálogo', value: stats.libros, icon: BookOpen, to: '/libros' },
    { label: 'Socios registrados', value: stats.socios, icon: Users, to: '/socios' },
    { label: 'Préstamos totales', value: stats.prestamos, icon: Repeat2, to: '/prestamos' },
    { label: 'Préstamos activos', value: stats.activos, icon: Database, to: '/prestamos' },
  ];

  return (
    <section className="space-y-6">
      <h1 className="text-2xl font-bold">Prototipo de gestión de biblioteca</h1>
      <p className="text-slate-600">
        Datos servidos por la API Express (<code className="bg-slate-200 px-1 rounded">localhost:3001</code>)
        desde la base MySQL <code className="bg-slate-200 px-1 rounded">biblioteca</code>.
      </p>

      {error && (
        <div className="bg-red-100 text-red-700 border border-red-300 rounded-md p-3 text-sm">
          {error}
        </div>
      )}

      <div className="grid grid-cols-2 md:grid-cols-4 gap-4">
        {cards.map(({ label, value, icon: Icon, to }) => (
          <Link
            key={label}
            to={to}
            className="bg-white rounded-lg shadow p-4 flex items-center gap-3 hover:shadow-md transition"
          >
            <Icon className="w-8 h-8 text-teal-700" />
            <div>
              <p className="text-2xl font-bold">{value}</p>
              <p className="text-xs text-slate-500">{label}</p>
            </div>
          </Link>
        ))}
      </div>
    </section>
  );
}
