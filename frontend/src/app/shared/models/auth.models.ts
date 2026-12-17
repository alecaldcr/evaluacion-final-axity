
export interface AuthRequest {
  usuario: string;
  contrasenia: string;
}

export interface AuthResponse {
  token: string;
  tipo: string;
}
