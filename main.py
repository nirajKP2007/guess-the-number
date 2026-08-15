import random

class NumberGuess:
    a = random.randint(1,100)
    

    def uinp(self):
        m = 0
        n = 0
        while m !=1 :
            value = int(input("Enter Your Number(between 1 and 100): ")) 
            if value >= 1 and value <= 100: 
                if self.a == value:
                 n += 1
                 m = 1
                 print(f"The number was {self.a} Corectly Guessed in {n} attempts.")
                
                elif self.a < value:
                 n +=1
                 print(f"Please Enter a Lower Value.")
                elif self.a > value:
                 n +=1
                 print(f"Please Enter a Higher Value.")
                else:
                 print ("Something Went Wrong")
            else:
                 print(f"Please Enter a Value between 1 and 100.")
            

niraj = NumberGuess()



niraj.uinp()



