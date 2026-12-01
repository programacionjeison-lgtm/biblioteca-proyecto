import { useEffect, useState } from 'react';
import toast from 'react-hot-toast';
import { api } from '../api';
import { BookPlus, Trash2 } from 'lucide-react';

const vacio = { isbn: '', titulo: '', anio_publicacion: '', autor_id: '', categoria_id: '' };

export default function Libros() {
  const [libros, setLibros] = useState([]);
  const [autores, setAutores] = useState([]);
  const [categorias, setCategorias] = useState([]);
  const [form, setForm] = useState(vacio);

  async function cargar() {
    try {
      const [l, a, c] = await Promise.all([
        api.get('/libros'),
        api.get('/autores'),
        api.get('/categorias'),
      ]);
      setLibros(l.data);
      setAutores(a.data);
      setCategorias(c.data);
    } catch {
      toast.error('Error cargando libros. ¿Está corriendo la API?');
    }
  }

  useEffect(() => {
    cargar();
  }, []);

  async function guardar(e) {
    e.preventDefault();
    try {
      const payload = { ...form, anio_publicacion: Number(form.anio_publicacion) };
      await api.post('/libros', payload);
      toast.success('Libro registrado');
      setForm(vacio);
      cargar();
    } catch (err) {
      toast.error(err.response?.data?.error || 'Error registrando el libro');
    }
  }

  async function eliminar(id) {
    try {
      await api.delete(`/libros/${id}`);
      toast.success('Libro eliminado');
      cargar();
    } catch (err) {
      toast.error(err.response?.data?.error || 'Error eliminando');
    }
  }

  return (
    <section className="space-y-4">
      <h1 className="text-2xl font-bold flex items-center gap-2">
        <BookPlus className="w-6 h-6 text-teal-700" /> Catálogo de libros
      </h1>

      {/* Formulario: POST /api/libros */}
      <form onSubmit={guardar} className="bg-white rounded-lg shadow p-4 grid md:grid-cols-6 gap-3 items-end">
        <input
          className="border rounded px-2 py-1.5 md:col-span-1"
          placeholder="ISBN"
          value={form.isbn}
          onChange={(e) => setForm({ ...form, isbn: e.target.value })}
          required
        />
        <input
          className="border rounded px-2 py-1.5 md:col-span-2"
          placeholder="Título"
          value={form.titulo}
          onChange={(e) => setForm({ ...form, titulo: e.target.value })}
          required
        />
        <input
          className="border rounded px-2 py-1.5"
          type="number" min="1450" max="2100"
          placeholder="Año"
          value={form.anio_publicacion}
          onChange={(e) => setForm({ ...form, anio_publicacion: e.target.value })}
          required
        />
        <select
          className="border rounded px-2 py-1.5"
          value={form.autor_id}
          onChange={(e) => setForm({ ...form, autor_id: e.target.value })}
          required
        >
          <option value="">Autor…</option>
          {autores.map((a) => <option key={a.id} value={a.id}>{a.nombre}</option>)}
        </select>
        <div className="flex gap-2">
          <select
            className="border rounded px-2 py-1.5 flex-1"
            value={form.categoria_id}
            onChange={(e) => setForm({ ...form, categoria_id: e.target.value })}
            required
          >
            <option value="">Categoría…</option>
            {categorias.map((c) => <option key={c.id} value={c.id}>{c.nombre}</option>)}
          </select>
          <button className="bg-teal-700 text-white px-3 py-1.5 rounded hover:bg-teal-800 whitespace-nowrap">
            Guardar
          </button>
        </div>
      </form>

      {/* Tabla: GET /api/libros (JOIN autor + categoría) */}
      <div className="bg-white rounded-lg shadow overflow-x-auto">
        <table className="w-full text-sm">
          <thead className="bg-slate-200 text-left">
            <tr>
              <th className="p-2">ISBN</th>
              <th className="p-2">Título</th>
              <th className="p-2">Año</th>
              <th className="p-2">Autor</th>
              <th className="p-2">Categoría</th>
              <th className="p-2">Estado</th>
              <th className="p-2"></th>
            </tr>
          </thead>
          <tbody>
            {libros.map((l) => (
              <tr key={l.id} className="border-t">
                <td className="p-2">{l.isbn}</td>
                <td className="p-2">{l.titulo}</td>
                <td className="p-2">{l.anio_publicacion}</td>
                <td className="p-2">{l.autor}</td>
                <td className="p-2">{l.categoria}</td>
                <td className="p-2">
                  <span className={l.disponible ? 'text-green-700' : 'text-orange-600'}>
                    {l.disponible ? 'Disponible' : 'Prestado'}
                  </span>
                </td>
                <td className="p-2 text-right">
                  <button onClick={() => eliminar(l.id)} title="Eliminar">
                    <Trash2 className="w-4 h-4 text-red-600 hover:text-red-800" />
                  </button>
                </td>
              </tr>
            ))}
            {libros.length === 0 && (
              <tr><td colSpan="7" className="p-4 text-center text-slate-400">Sin libros en el catálogo</td></tr>
            )}
          </tbody>
        </table>
      </div>
    </section>
  );
}
