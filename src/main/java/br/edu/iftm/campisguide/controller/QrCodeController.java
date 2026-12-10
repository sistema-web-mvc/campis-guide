package br.edu.iftm.campisguide.controller;

import br.edu.iftm.campisguide.model.QrCode;
import br.edu.iftm.campisguide.repository.QrCodeRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class QrCodeController {
    public QrCodeController(QrCodeRepository qrCodeRepository) {
        this.qrCodeRepository = qrCodeRepository;
    }

    private final QrCodeRepository qrCodeRepository;

    @GetMapping("/api/qrcodes/validar")
    public ResponseEntity<?> validar(@RequestParam String codigo) {
        return qrCodeRepository.buscarPorCodigo(codigo.trim())
                .<ResponseEntity<?>>map(qr -> ResponseEntity.ok(Map.of(
                        "id", qr.localId(), "nome", qr.nomeLocal())))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("mensagem", "QR Code não cadastrado.")));
    }
}
