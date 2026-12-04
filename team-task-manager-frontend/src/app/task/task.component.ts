import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Task, TaskPayload } from './task';
import { TaskService } from './task.service';

@Component({
  selector: 'app-task',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './task.component.html',
  styleUrl: './task.component.css'
})
export class TaskComponent implements OnInit {

  private readonly taskService = inject(TaskService);

  tasks: Task[] = [];
  loading = false;
  error = '';
  editingId: number | null = null;
  form: TaskPayload = this.emptyForm();

  ngOnInit(): void {
    this.loadTasks();
  }

  loadTasks(): void {
    this.loading = true;
    this.error = '';

    this.taskService.list().subscribe({
      next: (tasks) => {
        this.tasks = tasks;
        this.loading = false;
      },
      error: () => {
        this.error = 'Could not load tasks. Check that the API is running.';
        this.loading = false;
      },
    });
  }

  saveTask(): void {
    const payload: TaskPayload = {
      title: this.form.title.trim(),
      description: this.form.description?.trim() || '',
      completed: this.form.completed,
    };

    const request = this.editingId === null
      ? this.taskService.create(payload)
      : this.taskService.update(this.editingId, payload);

    request.subscribe({
      next: () => {
        this.cancelEdit();
        this.loadTasks();
      },
      error: () => {
        this.error = 'Could not save the task.';
      },
    });
  }

  editTask(task: Task): void {
    this.editingId = task.id;
    this.form = {
      title: task.title,
      description: task.description ?? '',
      completed: task.completed,
    };
  }

  removeTask(id: number): void {
    if (!confirm('Delete this task?')) return;

    this.taskService.delete(id).subscribe({
      next: () => this.loadTasks(),
      error: () => {
        this.error = 'Could not delete the task.';
      },
    });
  }

  cancelEdit(): void {
    this.editingId = null;
    this.form = this.emptyForm();
  }

  private emptyForm(): TaskPayload {
    return { title: '', description: '', completed: false };
  }

}