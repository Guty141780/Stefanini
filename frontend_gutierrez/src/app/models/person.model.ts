export interface Person {
  id?: number;
  nombre: string;
  apellido: string;
  fechaNacimiento: string;
  puesto: string;
  sueldo: number;
}

export interface ApiResponse<T> {
  status: boolean;
  msg: string;
  data: T[];
}
