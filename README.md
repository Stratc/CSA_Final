# Virtual CPU & Memory

A simple CPU and RAM simulator in Java that runs its own "assembly" language.

## Running it
To run a program put a file named `program.txt` in `src` directory, the default one calculates Fibonacci numbers up to 89.
There is also program1.txt which divides one register by another for specificed amount of times


## Instructions

| Format | What it does |
|---|---|
| `ldr\|register\|value` | Load a value into a register |
| `add\|reg1\|reg2\|output` | reg1 + reg2 |
| `sub\|reg1\|reg2\|output` | reg1 - reg2 |
| `mlt\|reg1\|reg2\|output` | reg1 * reg2 |
| `div\|reg1\|reg2\|output` | reg1 / reg2 |
| `ldtr\|ram\|address\|register` | Copy a register to RAM |
| `ldfr\|ram\|address\|register` | Copy RAM to a register |
| `jmp\|index` | Jump to an instruction (first is 0) |
| `skp\|ram\|address\|value` | Skip the next instruction if RAM equals value |
| `nskp\|ram\|address\|value` | Skip the next instruction if RAM does not equal value |
| `outr\|ram` | Print RAM |
| `outp` | Print program memory |
| `ext` | Stop the program |

- Registers are `A`, `B` or `C`
- `ram` is `0` or `1`, and `address` is `0` to `3`
- `value` is 8-bit binary, such as `00000101` for 5
- Math results go in the `output` register
- Lines containing `-` are treated as comments
