import axios from 'axios'
const URL = '/api/archivos'

export default {
  listar:            ()          => axios.get(URL),
  buscar:            (id)        => axios.get(`${URL}/${id}`),
  listarPorCliente:  (clienteId) => axios.get(`${URL}/cliente/${clienteId}`),
  guardar:           (data)      => axios.post(URL, data),
  actualizar:        (id, data)  => axios.put(`${URL}/${id}`, data),
  eliminar:          (id)        => axios.delete(`${URL}/${id}`)
}
