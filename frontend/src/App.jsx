import { Routes, Route } from 'react-router-dom';
import Navbar from './components/Navbar';
import Inicio from './pages/Inicio';
import Libros from './pages/Libros';
import Socios from './pages/Socios';
import Prestamos from './pages/Prestamos';


export default function App() {
  return (
    <div className="min-h-screen">
      <Navbar />
      <main className="max-w-6xl mx-auto p-4">
        <Routes>
          <Route path="/" element={<Inicio />} />
          <Route path="/libros" element={<Libros />} />
          <Route path="/socios" element={<Socios />} />
          <Route path="/prestamos" element={<Prestamos />} />
        </Routes>
      </main>
    </div>
  );
}
