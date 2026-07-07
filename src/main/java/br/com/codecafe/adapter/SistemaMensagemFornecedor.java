package br.com.codecafe.adapter;

class SistemaMensagemFornecedor {
    public void enviarTexto(String destinatario, String titulo, String mensagem) {
        System.out.println("[FORNECEDOR MSG] Para: " + destinatario);
        System.out.println("[FORNECEDOR MSG] Título: " + titulo);
        System.out.println("[FORNECEDOR MSG] Mensagem: " + mensagem);
    }

    public void enviarAviso(String destinatario, String codigoAviso, String detalhe) {
        System.out.println("[FORNECEDOR MSG] AVISO " + codigoAviso
                + " para " + destinatario + ": " + detalhe);
    }
}
