
export interface EmployeeRequest {
  numeroEmpleado: string;
  nombreCompleto: string;
  fechaNacimiento: string;
  telefono: string;
  usuario: string;
  contrasenia: string;
}

export interface EmployeeResponse {
  id: number;
  numeroEmpleado: string;
  nombreCompleto: string;
  fechaNacimiento: string;
  telefono: string;
  usuario: string;
}

