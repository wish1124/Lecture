class Dog:
    def __init__(self):
        self.age = 0
        self.height = 0
        self.name = None

    def bark(self):
        print("wof wof")

if __name__ == "__main__":
    dog = Dog()
    dog.bark()
