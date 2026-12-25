import { httpResource } from '@angular/common/http';
import { Component, computed } from '@angular/core';

/** Tela provisória: mostra se o aplicativo, o servidor e o banco estão conversando. */
@Component({
  selector: 'app-inicio',
  templateUrl: './inicio.html',
})
export class Inicio {
  private readonly saude = httpResource<{ status: string }>(() => '/api/actuator/health');

  protected readonly situacao = computed(() => {
    if (this.saude.isLoading()) return 'Conferindo o servidor...';
    return this.saude.hasValue() && this.saude.value().status === 'UP'
      ? 'Servidor e banco de dados no ar'
      : 'O servidor não respondeu';
  });
}
