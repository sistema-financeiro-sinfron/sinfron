import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';
import { Inicio } from './inicio';

describe('Inicio', () => {
  let servidor: HttpTestingController;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    servidor = TestBed.inject(HttpTestingController);
  });

  async function abrir(responder: () => void) {
    const tela = TestBed.createComponent(Inicio);
    tela.detectChanges();
    responder();
    await tela.whenStable();
    return (tela.nativeElement as HTMLElement).textContent;
  }

  it('mostra que o servidor está no ar', async () => {
    const texto = await abrir(() =>
      servidor.expectOne('/api/actuator/health').flush({ status: 'UP' }),
    );
    expect(texto).toContain('Servidor e banco de dados no ar');
  });

  it('avisa quando o servidor não responde', async () => {
    const texto = await abrir(() =>
      servidor
        .expectOne('/api/actuator/health')
        .flush(null, { status: 503, statusText: 'Service Unavailable' }),
    );
    expect(texto).toContain('O servidor não respondeu');
  });
});
