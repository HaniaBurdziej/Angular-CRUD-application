import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Element } from '../entity/element';

@Injectable({
  providedIn: 'root'
})
export class ElementService {

  constructor(private http: HttpClient) {}

  findAll(categoryId: string): Observable<Element[]> {
    return this.http.get<Element[]>(
      `/api/categories/${categoryId}/elements`
    );
  }

  findById(categoryId: string, elementId: string): Observable<Element> {
    return this.http.get<Element>(
      `/api/categories/${categoryId}/elements/${elementId}`
    );
  }

  create(categoryId: string, element: Element): Observable<void> {
    return this.http.post<void>(
      `/api/categories/${categoryId}/elements`,
      element
    );
  }

  update(categoryId: string, elementId: string, element: Element): Observable<void> {
    return this.http.put<void>(
      `/api/categories/${categoryId}/elements/${elementId}`,
      element
    );
  }

  delete(categoryId: string, elementId: string): Observable<void> {
    return this.http.delete<void>(
      `/api/categories/${categoryId}/elements/${elementId}`
    );
  }
}
