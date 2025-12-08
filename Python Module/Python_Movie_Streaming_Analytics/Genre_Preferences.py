allGenres = list()
uniqueGenres = set()
countGenres = dict()

print("Enter 10 genres:")
for i in range(0, 10):
    genre = input().lower()
    allGenres.append(genre)
    uniqueGenres.add(genre)

    if genre in countGenres:
        countGenres[genre] += 1
    else:
        countGenres[genre] = 1

print(allGenres)
print(uniqueGenres)
print(countGenres)

# Sample Input: Action Comedy Action Drama Horror Action Comedy Drama Thriller Action