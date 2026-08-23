import { Component, signal } from '@angular/core';
import { ListaVuelos } from './lista-vuelos/lista-vuelos';

@Component({
  selector: 'app-root',
  imports: [ListaVuelos],
  template: `
    <h1>Hello, {{ title() }}</h1>

    <app-lista-vuelos />
  `,
  styles: [],
})
export class App {
  protected readonly title = signal('aerolinea-frontend');
}
