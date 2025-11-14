import { Injectable } from '@angular/core';

export interface Persona {
  id?: number;
  nombre: string;
  edad: number;
  }

  @Injectable({
  providedIn: 'root',
})

export class Persona {
  constructor() {
    
  }
}



