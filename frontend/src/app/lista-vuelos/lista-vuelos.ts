import { CommonModule } from '@angular/common';
import { Component, OnInit, inject, signal } from '@angular/core';
import { Vuelo, VueloService } from '../vuelo.service';

@Component({
  selector: 'app-lista-vuelos',
  imports: [CommonModule],
  templateUrl: './lista-vuelos.html',
  styleUrl: './lista-vuelos.css',
})
export class ListaVuelos implements OnInit {
  private readonly vueloService = inject(VueloService);

  protected readonly vuelos = signal<Vuelo[]>([]);

  ngOnInit(): void {
    this.vueloService.listarVuelos().subscribe((vuelos) => {
      this.vuelos.set(vuelos);
    });
  }
}
