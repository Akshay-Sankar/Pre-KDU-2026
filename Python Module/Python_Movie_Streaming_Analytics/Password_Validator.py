password = input("Enter password: ")
confirmation = input("Re-enter password: ")

print(f"Input: \"{password}\" and \"{confirmation}\"")

print("Output: ")

passwordLength = len(password)
confirmationLength = len(confirmation)

print("Length 1:", passwordLength)
print("Length 2:", confirmationLength)

print("Lengths match:", passwordLength == confirmationLength)
print("Strings match:", password == confirmation)

