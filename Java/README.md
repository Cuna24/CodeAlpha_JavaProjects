# 📚 Student Grade Tracker — CodeAlpha Task

Um sistema em Java para registar notas de alunos e gerar relatórios.

## 📁 Estrutura
```
Java/
├── src/
│   ├── GradeTracker.java    ← Classe principal
│   └── Aluno.java           ← Modelo de dados
├── bin/                      ← Ficheiros compilados
└── README.md
```

## 🛠️ Como compilar

### Windows (PowerShell)
```powershell
cd C:\Users\asus\OneDrive\Desktop\Java
javac -d bin src\*.java
```

### Linux/Mac
```bash
cd ~/Desktop/Java
javac -d bin src/*.java
```

## ▶️ Como executar

### Windows (PowerShell)
```powershell
java -cp bin GradeTracker
```

### Linux/Mac
```bash
java -cp bin GradeTracker
```

## 📝 Como usar

1. Digite o nome do aluno
2. Digite a nota (0 a 10)
3. Repita até terminar (digite "sair")
4. Veja o relatório com:
   - Média geral da turma
   - Nota mais alta
   - Nota mais baixa

## 🔄 Exemplo de execução
```
=== CodeAlpha: Student Grade Tracker ===

Digite o nome do aluno (ou 'sair' para finalizar): João
Digite a nota de João (0 a 10): 8.5

Digite o nome do aluno (ou 'sair' para finalizar): Maria
Digite a nota de Maria (0 a 10): 9.2

Digite o nome do aluno (ou 'sair' para finalizar): sair

========================================
           RELATÓRIO DE NOTAS           
========================================
Nome do Aluno        | Nota      
----------------------------------------
João                 | 8.50      
Maria                | 9.20      
----------------------------------------
Média Geral da Turma: 8.85
Maior Nota: 9.20 (Maria)
Menor Nota: 8.50 (João)
========================================
```
