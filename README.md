# ⚽ Sistema de Controle de Aluguel de Quadra Society

## Descrição

Este sistema foi desenvolvido para auxiliar no controle de aluguéis de uma quadra de futebol society, substituindo o controle manual em caderno por uma solução digital mais segura e eficiente.

O objetivo é evitar conflitos de horários, melhorar o controle de pagamentos e facilitar a consulta de reservas.

---

## Estrutura do Sistema

## Tabela: Cliente

Responsável por armazenar os dados dos clientes que alugam a quadra.


| id       
| nome    
| telefone 

**Regras:**

* Não permitir cadastro com nome vazio
* Telefone pode ser obrigatório ou opcional (definir conforme necessidade)

---

###  Tabela: Horario

Responsável por armazenar os horários disponíveis da quadra.

| id         
| horaInicio 
| horaFim    
| valor     

**Regras:**

* Não permitir valores negativos
* Horário de início deve ser menor que o horário de fim

---

###  Tabela: Aluguel

Responsável por registrar os aluguéis realizados.

| id         
| data       
| cliente_id 
| valorTotal 

**Regras:**

* Deve estar vinculado a um cliente válido
* Valor total deve ser calculado automaticamente

---

### Tabela: Aluguel_Horario

Tabela intermediária para permitir múltiplos horários em um único aluguel.

| id        
| aluguel_id 
| horario_id 

**Regras:**

* Não permitir duplicidade de horário no mesmo aluguel
* Um horário não pode ser reservado duas vezes no mesmo dia

---

## Regras de Negócio

### Restrições

* Não permitir reservar horários já ocupados na mesma data
* Não permitir cadastro de:

    * Cliente com nome vazio
    * Horário com valor negativo



### Consultas

O sistema deve permitir:

* Consultar todos os aluguéis de um determinado dia
* Visualizar:

    * Cliente
    * Horários reservados
    * Valor total

---

##

#  Sistema de Controle de Biblioteca Escolar

Este sistema foi desenvolvido para auxiliar no controle de empréstimos de livros em uma biblioteca escolar, substituindo o uso de planilhas manuais por uma solução mais organizada e confiável.

O objetivo é evitar empréstimos duplicados, controlar a disponibilidade dos livros e facilitar o acompanhamento de devoluções.

---

## Estrutura do Sistema

### Tabela: Livro

| id         
| titulo     
| autor      
| quantidade 

**Regras:**

* Não permitir cadastro com título vazio
* Não permitir quantidade negativa

---

### Tabela: Aluno

| id    
| nome  
| turma 

**Regras:**

* Não permitir cadastro com nome vazio

### Tabela: Emprestimo

| id            
| aluno_id      
| livro_id      
| dataEmprestimo 
| dataDevolucao  

**Regras:**

* Deve estar vinculado a um aluno válido
* Deve estar vinculado a um livro válido
* Não permitir empréstimo se não houver quantidade disponível
* Ao realizar um empréstimo, diminuir a quantidade do livro
* Ao registrar devolução, aumentar a quantidade do livro

---

## Regras de Negócio

### Restrições

* Não permitir emprestar um livro sem estoque disponível
* Não permitir:

    * Livro com título vazio
    * Livro com quantidade negativa
    * Aluno com nome vazio

###

---

###

# 🍔 Sistema de Controle de Pedidos em Lanchonete

Este sistema foi desenvolvido para auxiliar no controle de pedidos de uma lanchonete, substituindo o uso de anotações em papel por uma solução mais organizada e confiável.

O objetivo é evitar erros nos pedidos, calcular corretamente os valores e facilitar o controle de faturamento.

---

## Estrutura do Sistema

### Tabela: Produto

| id    
| nome      
| descricao 
| preco   

---

### Tabela: Pedido

| id       
| data     
| valorTotal 

---

### Tabela: Pedido_Produto

| id         
| pedido_id  
| produto_id 
| quantidade 

---

## Regras de Negócio

* Não permitir cadastro de produto com nome vazio
* Não permitir cadastro de produto com preço negativo
* Um pedido deve ter pelo menos um produto para ser finalizado
* Permitir adicionar vários produtos em um mesmo pedido
* O valor total do pedido deve ser calculado automaticamente
* O valor total deve considerar a quantidade de cada produto
* Permitir consultar pedidos por data
* Permitir calcular o faturamento total por período

