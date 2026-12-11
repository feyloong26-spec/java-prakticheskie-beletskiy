"""Четыре задания из мастерской по рекурсии."""

import argparse


def sum_n(n: int) -> int:
    if n < 0:
        raise ValueError("n должно быть неотрицательным")
    if n <= 1:
        return n

    half, odd = divmod(n, 2)
    # Вторая половина содержит те же слагаемые, увеличенные на half.
    return 2 * sum_n(half) + half * half + odd * n


def power(base: int, exp: int) -> int:
    if exp < 0:
        raise ValueError("Степень должна быть неотрицательной")
    if exp == 0:
        return 1

    half_power = power(base, exp // 2)
    square = half_power * half_power
    return square * base if exp % 2 else square


def reverse_string(s: str) -> str:
    if len(s) < 2:
        return s

    middle = len(s) // 2
    return reverse_string(s[middle:]) + reverse_string(s[:middle])


def fib(n: int) -> int:
    if n < 0:
        raise ValueError("n должно быть неотрицательным")
    return _fib_pair(n)[0]


def _fib_pair(n: int) -> tuple[int, int]:
    if n == 0:
        return 0, 1

    current, following = _fib_pair(n // 2)
    even = current * (2 * following - current)
    odd = current * current + following * following
    return (odd, even + odd) if n % 2 else (even, odd)


def main() -> None:
    parser = argparse.ArgumentParser(description="Мастерская по рекурсии")
    tasks = parser.add_subparsers(dest="task", required=True)
    tasks.add_parser("sum").add_argument("n", type=int)
    power_parser = tasks.add_parser("power")
    power_parser.add_argument("base", type=int)
    power_parser.add_argument("exp", type=int)
    tasks.add_parser("reverse").add_argument("text")
    tasks.add_parser("fib").add_argument("n", type=int)
    arguments = parser.parse_args()

    try:
        match arguments.task:
            case "sum":
                result = sum_n(arguments.n)
            case "power":
                result = power(arguments.base, arguments.exp)
            case "reverse":
                result = reverse_string(arguments.text)
            case "fib":
                result = fib(arguments.n)
        print(result)
    except ValueError as error:
        parser.error(str(error))


if __name__ == "__main__":
    main()
