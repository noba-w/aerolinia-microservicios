import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';

export interface Vuelo {
  id: number;
  origen: string;
  destino: string;
  fecha: string;
}

@Injectable({
  providedIn: 'root',
})
export class VueloService {
  private readonly http = inject(HttpClient);
  private readonly vuelosUrl = 'http://localhost:8081/api/vuelos';

  listarVuelos(): Observable<Vuelo[]> {
    return this.http.get<Vuelo[]>(this.vuelosUrl);
  }
}
