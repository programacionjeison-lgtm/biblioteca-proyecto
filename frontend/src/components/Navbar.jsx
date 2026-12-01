import { NavLink } from "react-router-dom";
import {BookOpen, Users,Repeat2, Library, icons} from 'lucide-react'

const links = [
    { to: '/', label: 'Inicio', icon: Library},
    { to: '/libros', label: 'Libros', icon: BookOpen},
    { to: '/socios', label: 'Socios', icon: Users},
    { to: '/prestamos', label: 'Prestamos', icon: Repeat2},

]

export default function Navbar() {
  return (
    <header className="bg-teal-700 text-white shadow">
      <div className="max-w-6xl mx-auto flex items-center gap-2 px-4 py-3">
        <Library className="w-6 h-6" />
        <span className="font-bold text-lg mr-6">Biblioteca SENA</span>
        <nav className="flex gap-1">
          {links.map(({ to, label, icon: Icon }) => (
            <NavLink
              key={to}
              to={to}
              end={to === '/'}
              className={({ isActive }) =>
                `flex items-center gap-1.5 px-3 py-1.5 rounded-md text-sm transition
                 ${isActive ? 'bg-white text-teal-700 font-semibold' : 'hover:bg-teal-600'}`
              }
            >
              <Icon className="w-4 h-4" />
              {label}
            </NavLink>
          ))}
        </nav>
      </div>
    </header>
  );
}