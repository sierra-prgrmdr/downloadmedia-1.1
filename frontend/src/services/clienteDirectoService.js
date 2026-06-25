import axios from 'axios'
const URL = '/api/clientes-directos'

export default {
  listar:      ()        => axios.get(URL),
  buscar:      (id)      => axios.get(`${URL}/${id}`),
  guardar:     (data)    => axios.post(URL, data),
  actualizar:  (id, data)=> axios.put(`${URL}/${id}`, data),
  eliminar:    (id)      => axios.delete(`${URL}/${id}`)
}
