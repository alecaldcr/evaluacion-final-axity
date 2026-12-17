
export interface RentalRequest {
  idCliente: number;
  idVehiculo: number;
  idEmpleado: number;
  fechaInicio: string;
}

export interface RentalResponse {
  id: number;
  idCliente: number;
  idVehiculo: number;
  idEmpleado: number;
  fechaInicio: string;
  fechaDevolucion: string | null;
  tarifa: number;
  estado: string;
}
