import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { PersonService } from '../../services/person.service';
import { Person } from '../../models/person.model';

@Component({
  selector: 'app-person-form',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './person-form.component.html',
  styleUrls: ['./person-form.component.css']
})
export class PersonFormComponent implements OnInit {

  person: Person = {
    nombre: '',
    apellido: '',
    fechaNacimiento: '',
    puesto: '',
    sueldo: 0
  };

  isEdit = false;
  personId: number | null = null;
  message = '';

  constructor(
    private personService: PersonService,
    private route: ActivatedRoute,
    private router: Router
  ) {}

  ngOnInit(): void {
    const id = this.route.snapshot.paramMap.get('id');
    if (id) {
      this.isEdit = true;
      this.personId = +id;
      this.personService.getById(this.personId).subscribe({
        next: (res) => {
          if (res.status && res.data && res.data.length > 0) {
            this.person = res.data[0];
          } else {
            this.message = 'Persona no encontrada';
          }
        },
        error: () => {
          this.message = 'Error al cargar persona';
        }
      });
    }
  }

  save(): void {
    if (this.isEdit && this.personId) {
      this.personService.update(this.personId, this.person).subscribe({
        next: (res) => {
          if (res.status) {
            this.router.navigate(['/']);
          } else {
            this.message = res.msg;
          }
        },
        error: () => {
          this.message = 'Error al actualizar';
        }
      });
    } else {
      this.personService.create(this.person).subscribe({
        next: (res) => {
          if (res.status) {
            this.router.navigate(['/']);
          } else {
            this.message = res.msg;
          }
        },
        error: () => {
          this.message = 'Error al crear persona';
        }
      });
    }
  }

  cancel(): void {
    this.router.navigate(['/']);
  }
}
