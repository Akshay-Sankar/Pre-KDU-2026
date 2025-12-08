import csv

movieCount = dict()

try:
    with open("watchlist.csv", newline="", encoding="utf-8") as file:
        reader = csv.reader(file)

        for movies in reader:
            for movie in movies:
                if movie in movieCount:
                    movieCount[movie] += 1
                else:
                    movieCount[movie] = 1

    topMovies = sorted(movieCount.items(), key=lambda x: x[1], reverse=True)[:3]

    for movie, count in topMovies:
        print(movie, count)
except:
    print("File not found")