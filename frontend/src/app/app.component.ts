import { Component, OnInit } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-root',
  template: `
    <h1>POC Frontend Angular</h1>
    <button (click)="callApi()">Chamar API</button>
    <div *ngIf="response">
      <h3>Resposta da API:</h3>
      <pre>{{ response | json }}</pre>
    </div>
  `
})
export class AppComponent {
  response: any;

  constructor(private http: HttpClient) {}

  callApi() {
    this.http.get('http://localhost:9000/api/hello')
      .subscribe(data => this.response = data);
  }
}
