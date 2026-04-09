import React, { useEffect, useState } from "react";
import axios from "../services/api";
import { BarChart, Bar, XAxis, YAxis, Tooltip, Legend } from "recharts";

function Dashboard() {
  const [usuarios, setUsuarios] = useState([]);

  useEffect(() => {
    axios.get("/external/usuarios-random")
      .then(res => {
        console.log("Respuesta API:", res.data);
        // Aquí aseguramos que se use el arreglo correcto
        setUsuarios(res.data.results || []);
      })
      .catch(err => console.error(err));
  }, []);

  return (
    <div className="container mt-4">
      <h2>Estadísticas de Usuarios</h2>
      {usuarios.length > 0 ? (
        <BarChart width={800} height={400} data={usuarios}>
          <XAxis dataKey="name.first" />
          <YAxis />
          <Tooltip />
          <Legend />
          <Bar dataKey="dob.age" fill="#007bff" />
        </BarChart>
      ) : (
        <p>No hay datos disponibles</p>
      )}
    </div>
  );
}

export default Dashboard;