import math
print("sum of digits")
num=int(input("enter number: "))
number=abs(num)
sum=0
while number!=0:
    reminder=number%10
    sum+=reminder
    number=int(number/10)
print(sum)
print("================================")

str=str(input("enter a string : "))
char=list(str)
count=0
for i in range(len(char)):
    if(char[i]=='a' or char[i]=='e' or char[i]=='i' or char[i]=='0' or char[i]=='u' ):
        count=count+1
print("total vowels in a string is :",count)

print("==============================")

list=[10,45,23,89,12]
x=max(list)
print("maximum number is:",x)

print("=============================")

sal=[30000,40000,100000,80000]
subha =list(filter(lambda x: x>30000, sal))
print("filtered salary: ",subha)

inc=list(map(lambda y:((y/100)*10)+y,sal))
print("increased salary by 10%:",inc)



