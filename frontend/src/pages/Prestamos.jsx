import { useEffect, useState } from 'react';
import toast from 'react-hot-toast';
import { api } from '../api';
import { Repeat2, Undo2 } from 'lucide-react';

export default function Prestamos() {
  const [prestamos, setPrestamos] = useState([]);
  const [libros, setLibros] = useState([]);
  const [socios, setSocios] = useState([]);
  const [form, setForm] = useState({ libro_id: '', socio_id: '' });

  async function cargar() {
    try {
      const [p, l, s] = await Promise.all([
        api.get('/prestamos'),
        api.get('/libros'),
        api.get('/socios'),
      ]);
      setPrestamos(p.data);
      setLibros(l.data);
      setSocios(s.data);
    } catch {
      toast.error('Error cargando préstamos. ¿Está corriendo la API?');
    }
  }

  useEffect(() => { cargar(); }, []);

  async function prestar(e) {
    e.preventDefault();
    if (!form.libro_id || !form.socio_id) {
      toast.error('Seleccione libro y socio');
      return;
    }
    try {
      await api.post('/prestamos', { libro_id: Number(form.libro_id), socio_id: Number(form.socio_id) });
      toast.success('Préstamo registrado');
      setForm({ libro_id: '', socio_id: '' });
      cargar(); 
    } catch (err) {
      toast.error(err.response?.data?.error || 'Error registrando el préstamo');
    }
  }

  async function devolver(id) {
    try {
      await api.put(`/prestamos/${id}/devolver`);
      toast.success('Préstamo devuelto');
      cargar();
    } catch (err) {
      toast.error(err.response?.data?.error || 'Error devolviendo');
    }
  }

  const disponibles = libros.filter((l) => l.disponible === 1);

  return (
    <section className="space-y-4">
      <h1 className="text-2xl font-bold flex items-center gap-2">
        <Repeat2 className="w-6 h-6 text-teal-700" /> Préstamos
      </h1>

      <form onSubmit={prestar} className="bg-white rounded-lg shadow p-4 flex flex-wrap gap-3 items-end">
        <select className="border rounded px-2 py-1.5" value={form.libro_id}
          onChange={(e) => setForm({ ...form, libro_id: e.target.value })}>
          <option value="">Libro disponible…</option>
          {disponibles.map((l) => (
            <option key={l.id} value={l.id}>{l.titulo}</option>
          ))}
        </select>
        <select className="border rounded px-2 py-1.5" value={form.socio_id}
          onChange={(e) => setForm({ ...form, socio_id: e.target.value })}>
          <option value="">Socio…</option>
          {socios.map((s) => (
            <option key={s.id} value={s.id}>{s.nombre}</option>
          ))}
        </select>
        <button className="bg-teal-700 text-white px-3 py-1.5 rounded hover:bg-teal-800">
          Registrar préstamo
        </button>
      </form>

      <div className="bg-white rounded-lg shadow overflow-x-auto">
        <table className="w-full text-sm">
          <thead className="bg-slate-200 text-left">
            <tr>
              <th className="p-2">#</th>
              <th className="p-2">Libro</th>
              <th className="p-2">Socio</th>
              <th className="p-2">Préstamo</th>
              <th className="p-2">Devolución</th>
              <th className="p-2">Estado</th>
              <th className="p-2"></th>
            </tr>
          </thead>
          <tbody>
            {prestamos.map((p) => (
              <tr key={p.id} className="border-t">
                <td className="p-2">{p.id}</td>
                <td className="p-2">{p.libro}</td>
                <td className="p-2">{p.socio}</td>
                <td className="p-2">{p.fecha_prestamo}</td>
                <td className="p-2">{p.fecha_devolucion || '—'}</td>
                <td className="p-2">
                  <span className={p.fecha_devolucion ? 'text-slate-500' : 'text-orange-600 font-medium'}>
                    {p.fecha_devolucion ? 'Devuelto' : 'Activo'}
                  </span>
                </td>
                <td className="p-2 text-right">
                  {!p.fecha_devolucion && (
                    <button onClick={() => devolver(p.id)}
                      className="flex items-center gap-1 text-teal-700 hover:text-teal-900">
                      <Undo2 className="w-4 h-4" /> Devolver
                    </button>
                  )}
                </td>
              </tr>
            ))}
            {prestamos.length === 0 && (
              <tr><td colSpan="7" className="p-4 text-center text-slate-400">Sin préstamos registrados</td></tr>
            )}
          </tbody>
        </table>
      </div>
    </section>
  );
}
