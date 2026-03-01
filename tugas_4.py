class Stack:
    def __init__(self, capacity):
        self.capacity = capacity
        self.data = []
        self.top = -1

    def push(self, value):
        if self.top < self.capacity - 1:
            self.data.append(value)
            self.top += 1
        else:
            print("Stack Overflow")

    def pop(self):
        if not self.is_empty():
            self.top -= 1
            return self.data.pop()
        else:
            print("Stack Underflow")
            return None

    def peek(self):
        if not self.is_empty():
            return self.data[self.top]
        return None

    def is_empty(self):
        return self.top == -1


def precedence(op):
    """
    Menentukan tingkat prioritas operator
    """
    if op in ('+', '-'):
        return 1
    elif op in ('*', '/'):
        return 2
    elif op == '^':
        return 3
    return 0


def is_operator(ch):
    """
    Mengecek apakah karakter adalah operator
    """
    return ch in ['+', '-', '*', '/', '^']


def infix_to_postfix(expression):
    """
    Algoritma:
    - Jika operand → langsung ke output
    - Jika '(' → push ke stack
    - Jika ')' → pop hingga '('
    - Jika operator → pop operator dengan prioritas >=
    """

    stack = Stack(len(expression))
    postfix = ""

    print("\n===== PROSES KONVERSI INFIX KE POSTFIX =====")

    for ch in expression:

        # Jika operand
        if ch.isdigit():
            postfix += ch
            print(f"Output angka: {ch}")

        # Jika tanda kurung buka
        elif ch == '(':
            stack.push(ch)
            print("Push '(' ke stack")

        # Jika tanda kurung tutup
        elif ch == ')':
            while not stack.is_empty() and stack.peek() != '(':
                popped = stack.pop()
                postfix += popped
                print(f"Pop {popped} ke output")
            stack.pop()  # Menghapus '('
            print("Pop '(' dari stack")

        # Jika operator
        elif is_operator(ch):
            while (not stack.is_empty() and
                   precedence(stack.peek()) >= precedence(ch)):
                popped = stack.pop()
                postfix += popped
                print(f"Pop {popped} karena prioritas lebih tinggi/sama")

            stack.push(ch)
            print(f"Push operator: {ch}")

    # Pop sisa operator
    while not stack.is_empty():
        popped = stack.pop()
        postfix += popped
        print(f"Pop sisa {popped} ke output")

    return postfix


# ===============================================================
# EVALUASI POSTFIX
# ===============================================================
def evaluate_postfix(postfix):
    """
    Algoritma:
    - Jika operand → push ke stack
    - Jika operator → pop 2 operand, hitung, push hasil
    """

    stack = Stack(len(postfix))

    print("\n===== PROSES EVALUASI POSTFIX =====")

    for ch in postfix:

        # Jika operand
        if ch.isdigit():
            stack.push(int(ch))
            print(f"Push angka: {ch}")

        # Jika operator
        elif is_operator(ch):
            b = stack.pop()
            a = stack.pop()

            print(f"Pop {b} dan {a} → Hitung: {a} {ch} {b}")

            if ch == '+':
                result = a + b
            elif ch == '-':
                result = a - b
            elif ch == '*':
                result = a * b
            elif ch == '/':
                result = a / b
            elif ch == '^':
                result = a ** b

            stack.push(result)
            print(f"Push hasil: {result}")

    return stack.pop()


# ===============================================================
# PROGRAM UTAMA
# ===============================================================
def main():
    print("=================================================")
    print(" PROGRAM EKSPRESI ARITMATIKA")
    print("=================================================")

    expression = input("Masukkan ekspresi infix (tanpa spasi): ")

    postfix = infix_to_postfix(expression)

    print("\nPostfix Expression :", postfix)

    result = evaluate_postfix(postfix)

    print("\n=================================================")
    print("HASIL AKHIR :", result)
    print("=================================================")


if __name__ == "__main__":
    main()