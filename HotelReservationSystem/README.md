# 🏨 Hotel Reservation System — CodeAlpha Task

Um sistema em Java para gerenciar reservas de hotel com diferentes categorias de quartos.

## 📁 Estrutura

```
HotelReservationSystem/
├── src/
│   ├── SistemaHotel.java   ← Classe principal
│   ├── Quarto.java         ← Modelo de quarto
│   └── Reserva.java        ← Modelo de reserva
├── bin/                     ← Ficheiros compilados
└── README.md
```

## 🛠️ Como compilar

### Windows (PowerShell)
```powershell
cd C:\Users\asus\OneDrive\Desktop\CodeAlpha_Projects\HotelReservationSystem
javac -d bin src\*.java
```

### Linux/Mac
```bash
cd ~/Desktop/CodeAlpha_Projects/HotelReservationSystem
javac -d bin src/*.java
```

## ▶️ Como executar

### Windows (PowerShell)
```powershell
java -cp bin SistemaHotel
```

### Linux/Mac
```bash
java -cp bin SistemaHotel
```

## 📝 Funcionalidades

1. **Ver Quartos Disponíveis** — Lista todos os quartos livres com preço
2. **Fazer uma Reserva** — Seleciona hóspede, quarto, noites e efetua pagamento
3. **Cancelar uma Reserva** — Liberta o quarto e processa estorno
4. **Sair** — Encerra o sistema

## 🏨 Categorias de Quartos

- **Standard**: R$ 150.00/noite
- **Deluxe**: R$ 280.00/noite
- **Suite**: R$ 500.00/noite

## 🔄 Exemplo de execução

```
=== CodeAlpha: Hotel Reservation System ===

1. Ver Quartos Disponíveis
2. Fazer uma Reserva
3. Cancelar uma Reserva
4. Sair
Escolha uma opção: 1

--- QUARTOS DISPONÍVEIS ---
Número     | Categoria       | Preço Diária
------------------------------------------
101        | Standard        | R$ 150.00    
102        | Standard        | R$ 150.00    
201        | Deluxe          | R$ 280.00    
202        | Deluxe          | R$ 280.00    
301        | Suite           | R$ 500.00    
```
