
year=month=p=0

month_names=("JANUARY","FEBRUARY","MARCH","APRIL","MAY","JUNE","JULY","AUGUST","SEPTEMBER","OCTOBER","NOVEMBER","DECEMBER")

def ip():
    global year,month
    try:
        year=int(input("Enter year\n"))
        if year<1900:
            print("We are sorry to inform that the requested year's calendar is not available.")
            exit(0)
        month=int(input("Enter the month number\n"))
    except Exception as e:
        print("Error: Wrong Input!",e)
        ip()
    
def start():
    global p
    mm=0
    for i in range (1900,year,1) :
        if (i%4==0 and i%100!=0) or i%400==0:
            mm+=2
        else:
            mm+=1
    p=(mm+1)

def leap(mn):
    global year
    b=0
    if (mn<=7 and mn%2==1)or(mn>=8 and mn%2==0):
        b=31
    elif((year%4==0 and year%100 !=0)or (year%400==0)) and mn==2:
        b=29
    elif mn==2:
        b=28
    else:
        b=30
    return b

def monthp():
    global p,month,month_names
    k=0
    print(month_names[month-1])
    print("S\tM\tT\tW\tT\tF\tS")
    for i in range(1,month,1):
        p+=leap(i)
    p=p%7+1
    for k in range(1,p,1):
        print("\t",end="")
    for j in range(1,leap(month)+1,1):
        print(j,"\t",end="")
        p+=1
        if(p==8 or k%7==0):
            print()
            p=1

def yearp():
    global p
    p=p%7+1
    for i in range(1,month,1):
        b=leap(i)
        print(month_names[i-1],": ")
        print("S\tM\tT\tW\tT\tF\tS")
        k=0
        for k in range(1,p,1):
            print("\t",end="")
        k+=1
        for j in range(1,b+1,1):
            print(j ,"\t", end="")
            p+=1
            if p==8 or k%7==0:
                print()
                p=1
            k+=1
        print()

def main():
    ip()
    start()
    global month
    if month<=12:
        monthp()
    elif month==13:
        yearp()
    else:
        print("Wrong Input!! There is no month",month)
    
if __name__=="__main__":
    main()