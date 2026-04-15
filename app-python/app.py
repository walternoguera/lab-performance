import time

while True:
    x = 0
    for i in range(10_000_000):
        x += i
    print("Running Python...")
    time.sleep(1)
