import { useEffect, useState } from 'react';
import toast from 'react-hot-toast';
import { api } from '../api';
import { Users, Trash2 } from 'lucide-react';

const vacio = { documento: '', nombre: '', correo: '', telefono: '' };

export default function Socios() {
  const [socios, setSocios] = useState([]);
  const [form, setForm] = useState(vacio);

  async function cargar() {
    try {
      const r = await api.get('/socios');
      setSocios(r.data);
    } catch {
      toast.error('Error cargando socios. ¿Está corriendo la API?');
    }
  }

  useEffect(() => { cargar(); }, []);

  async function guardar(e) {
    e.preventDefault();
    try {
      await api.post('/socios', form);
      toast.success('Socio registrado');
      setForm(vacio);
      cargar();
    } catch (err) {
      toast.error(err.response?.data?.error || 'Error registrando el socio');
    }
  }

  async function eliminar(id) {
    try {
      await api.delete(`/socios/${id}`);
      toast.success('Socio eliminado');
      cargar();
    } catch (err) {
      toast.error(err.response?.data?.error || 'Error eliminando');
    }
  }

  return (
    <section className="space-y-4">
      <h1 className="text-2xl font-bold flex items-center gap-2">
        <Users className="w-6 h-6 text-teal-700" /> Socios de la biblioteca
      </h1>

      <form onSubmit={guardar} className="bg-white rounded-lg shadow p-4 grid md:grid-cols-5 gap-3 items-end">
        <input className="border rounded px-2 py-1.5" placeholder="Documento (cédula)"
          value={form.documento} onChange={(e) => setForm({ ...form, documento: e.target.value })} required />
        <input className="border rounded px-2 py-1.5 md:col-span-2" placeholder="Nombre completo"
          value={form.nombre} onChange={(e) => setForm({ ...form, nombre: e.target.value })} required />
        <input className="border rounded px-2 py-1.5" type="email" placeholder="Correo"
          value={form.correo} onChange={(e) => setForm({ ...form, correo: e.target.value })} required />
        <div className="flex gap-2">
          <input className="border rounded px-2 py-1.5 flex-1" placeholder="Teléfono"
            value={form.telefono} onChange={(e) => setForm({ ...form, telefono: e.target.value })} />
          <button className="bg-teal-700 text-white px-3 py-1.5 rounded hover:bg-teal-800 whitespace-nowrap">
            Guardar
          </button>
        </div>
      </form>

      <div className="bg-white rounded-lg shadow overflow-x-auto">
        <table className="w-full text-sm">
          <thead className="bg-slate-200 text-left">
            <tr>
              <th className="p-2">Documento</th>
              <th className="p-2">Nombre</th>
              <th className="p-2">Correo</th>
              <th className="p-2">Teléfono</th>
              <th className="p-2">Ingreso</th>
              <th className="p-2"></th>
            </tr>
          </thead>
          <tbody>
            {socios.map((s) => (
              <tr key={s.id} className="border-t">
                <td className="p-2">{s.documento}</td>
                <td className="p-2">{s.nombre}</td>
                <td className="p-2">{s.correo}</td>
                <td className="p-2">{s.telefono || '—'}</td>
                <td className="p-2">{s.fecha_ingreso}</td>
                <td className="p-2 text-right">
                  <button onClick={() => eliminar(s.id)} title="Eliminar">
                    <Trash2 className="w-4 h-4 text-red-600 hover:text-red-800" />
                  </button>
                </td>
              </tr>
            ))}
            {socios.length === 0 && (
              <tr><td colSpan="6" className="p-4 text-center text-slate-400">Sin socios registrados</td></tr>
            )}
          </tbody>
        </table>
      </div>
    </section>
  );
}
