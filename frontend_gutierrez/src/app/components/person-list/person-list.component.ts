import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { PersonService } from '../../services/person.service';
import { Person } from '../../models/person.model';

@Component({
  selector: 'app-person-list',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './person-list.component.html',
  styleUrls: ['./person-list.component.css']
})
export class PersonListComponent implements OnInit {

  persons: Person[] = [];
  message = '';

  constructor(private personService: PersonService, private router: Router) {}

  ngOnInit(): void {
    this.loadPersons();
  }

  loadPersons(): void {
    this.personService.getAll().subscribe({
      next: (res) => {
        if (res.status) {
          this.persons = res.data || [];
        } else {
          this.message = res.msg;
        }
      },
      error: (err) => {
        this.message = 'Error al conectar con el servidor';
      }
    });
  }

  create(): void {
    this.router.navigate(['/person/new']);
  }

  edit(id: number): void {
    this.router.navigate(['/person/edit', id]);
  }

  delete(id: number): void {
    if (confirm('¿Está seguro de eliminar esta persona?')) {
      this.personService.delete(id).subscribe({
        next: (res) => {
          this.message = res.msg;
          this.loadPersons();
        },
        error: () => {
          this.message = 'Error al eliminar';
        }
      });
    }
  }
}
