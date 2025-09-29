print("="*40)
print("\t\033[1;32m 50/30/20 Budget Calculator\033[0m")
print("="*40)
print(f"This calculator follows the 50/30/20 rule of saving. \nUse the previous month's expenditures to adjust your budget as needed.")
print("="*70)
print()
inc = float(input("Enter net income: "))
inc50 = inc * (50/100)
inc30 = inc * (30/100)
inc20 = inc * (20/100)
print()
print(f"Following 50/30/20, your financial split should be:\n\n Needs:\t\t{inc50:.2f} \n Wants:\t\t{inc30:.2f} \nSavings\Debt:\t{inc20:.2f}")
print()
print("\tMonthly Expenses\t")
print("="*50)
housex = float(input("Mortgage/Rent and\nHousing Expenses:\t"))
utilx = float(input("Utilities:\t\t"))
transx = float(input("Transportation:\t\t"))
healthx = float(input("Healthcare:\t\t"))
petx = float(input("Petcare:\t\t"))
print()
additional_expense = {}
cost = housex + utilx + transx + healthx + petx
while True:
    more = input("Add additional expense categories? (y/n): ")
    if more.lower().strip() == "y":
        num = int(input("How many more expense categories?:"))
        for i in range(num):
            name = input(f"Category name: #{i+1}: \t")
            amount = float(input(f"Cost for {name}: \t"))
            additional_expense[name] = amount
            cost += amount
    else:
        break
print(f"Total expenses: \t\t${cost}")
print()

costp = 100 * (cost/inc)
spend = cost - inc50
if spend > 0:
    print(f"This is equal to {costp:.2f}% of your income. You are ${spend:.2f} over the 50% goal.")
else:
    print(f"🎊This is equal to {costp:.2f}% of your income. You are ${-spend:.2f} below the 50% goal🎊")

remain = inc - cost
if remain >= 0:
    print(f"Remaining funds:\t\t ${remain:.2f}")
else:
    print(f"Overspent by: \t\t${-remain:.2f}")

print("="*50)
print("="*50)
print("Thank you for using the 50/30/20 Budget Calculator. Goodbye!")