class StackChar:
    def __init__(self, size):
        self.data = []
        self.capacity = size

    def push(self, value):
        if len(self.data) < self.capacity:
            self.data.append(value)

    def pop(self):
        return self.data.pop()

    def peek(self):
        return self.data[-1]

    def is_empty(self):
        return len(self.data) == 0


class StackDouble:
    def __init__(self, size):
        self.data = []
        self.capacity = size

    def push(self, value):
        if len(self.data) < self.capacity:
            self.data.append(value)

    def pop(self):
        return self.data.pop()

    def is_empty(self):
        return len(self.data) == 0


def precedence(op):
    if op in ['+', '-']:
        return 1
    if op in ['*', '/']:
        return 2
    if op == '^':
        return 3
    return 0


def is_operator(c):
    return c in ['+', '-', '*', '/', '^']


def is_digit_or_dot(c):
    return c.isdigit() or c == '.'


def infix_to_postfix(expr):
    stack = StackChar(len(expr) * 2)
    postfix = []

    print("\n===== PROSES KONVERSI INFIX KE POSTFIX =====")

    prev = ' '

    i = 0
    while i < len(expr):
        ch = expr[i]

        if is_digit_or_dot(ch):
            number = ""
            while i < len(expr) and is_digit_or_dot(expr[i]):
                number += expr[i]
                i += 1

            postfix.append(number)
            print("Output angka:", number)

            prev = number[-1]
            continue

        if ch == '(' and (prev.isdigit() or prev == ')'):
            while (not stack.is_empty() and 
                   precedence(stack.peek()) >= precedence('*')):
                popped = stack.pop()
                postfix.append(popped)
                print("Pop", popped, "karena implicit *")

            stack.push('*')
            print("Push implicit * sebelum '('")

        if ch == '(':
            stack.push(ch)
            print("Push '(' ke stack")
            prev = ch
            i += 1
            continue

        if ch == ')':
            while not stack.is_empty() and stack.peek() != '(':
                popped = stack.pop()
                postfix.append(popped)
                print("Pop", popped, "ke output")

            if not stack.is_empty():
                stack.pop()
                print("Pop '(' dari stack")

            prev = ch
            i += 1
            continue

        if is_operator(ch):
            while (not stack.is_empty() and 
                   precedence(stack.peek()) >= precedence(ch)):
                popped = stack.pop()
                postfix.append(popped)
                print("Pop", popped, "karena prioritas lebih tinggi/sama")

            stack.push(ch)
            print("Push operator:", ch)
            prev = ch
            i += 1
            continue

        prev = ch
        i += 1

    while not stack.is_empty():
        popped = stack.pop()
        postfix.append(popped)
        print("Pop sisa", popped, "ke output")

    return " ".join(postfix)


def evaluate_postfix(postfix):
    stack = StackDouble(100)

    print("\n===== PROSES EVALUASI POSTFIX =====")

    tokens = postfix.split()

    for token in tokens:
        if token.replace('.', '', 1).isdigit():
            num = float(token)
            stack.push(num)
            print("Push angka:", num)

        elif len(token) == 1 and is_operator(token):
            b = stack.pop()
            a = stack.pop()

            print(f"Pop {b} dan {a} → Hitung: {a} {token} {b}")

            if token == '+':
                result = a + b
            elif token == '-':
                result = a - b
            elif token == '*':
                result = a * b
            elif token == '/':
                result = a / b
            elif token == '^':
                result = a ** b

            stack.push(result)
            print("Push hasil:", result)

    return stack.pop()


def main():
    print("=================================================")
    print(" PROGRAM EKSPRESI ARITMATIKA")
    print("=================================================")

    expr = input("Masukkan ekspresi infix (tanpa spasi): ").strip()

    postfix = infix_to_postfix(expr)

    print("\nPostfix Expression :", postfix)

    hasil = evaluate_postfix(postfix)

    print("\n=================================================")
    print("HASIL AKHIR :", hasil)
    print("=================================================")


if __name__ == "__main__":
    main()