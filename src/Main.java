Scanner sc = new Scanner(System.in);

void main() {

    System.out.println("1.");
    System.out.println("2.");
    System.out.println("3.");
    System.out.println("4.");
    System.out.println("5.");


    int choice = sc.nextInt();
    switch (choice) {
        case 1:
            System.out.println("1.");

            List<Integer> orders = List.of(120, 499, 50, 1200, 999, 300, 75, 499, 1500);

            List<Integer> divisible = orders.stream().sorted().filter((cx) -> cx % 2 == 0).toList();

            int sum = orders.stream().filter((x) -> x > 200).mapToInt(x -> x).sum();

            System.out.println("Dělitelné 3: " + divisible);
            System.out.println("Celková částka nad 200 Kč " + sum);

            break;
        case 2:
            System.out.println("2.");

            List<String> emails = List.of(
                    "ana.novak@skola.cz", "tomas@firma.com", "eva@skola.cz",
                    "info@skola.cz", "x@y.cz", "jan.kral@firma.com"
            );

            List<String> skola = emails.stream().filter((cx) -> cx.contains("@skola.cz")).collect(Collectors.toList());
            System.out.println("Domena skola.cz: " + skola.toString());

            List<String> usernames =  emails.stream().filter((cx) -> cx.contains("@skola.cz")).collect(Collectors.toList());
            System.out.println("Uživatelská jména skola.cz: " + usernames.toString());

            break;
        case 3:
            System.out.println("3.");

            List<Integer> nums = List.of(18, 4, 27, 9, 12, 33, 5);

            Optional<Integer> min =  nums.stream().filter((cx) -> cx % 6 == 0).min(Integer::compareTo);

            if (min.isPresent()){
                System.out.println("OK: " + min.get());
            }
            else{
                System.out.println("OK: 0");
            }

            break;
        case 4:
            System.out.println("4.");

            List<Movie> movies = List.of(
                    new Movie("Matrix", 8.7),
                    new Movie("Avatar", 7.8),
                    new Movie("Shrek", 7.9),
                    new Movie("Intersellar", 8.6),
                    new Movie("Cats", 2.7)
            );

            List<String> titles = movies.stream().filter((m) -> m.getRating() > 8.0).map(Movie::getTitle).collect(Collectors.toList());
            System.out.println("Názvy: " + titles.toString());

            OptionalDouble avg = movies.stream().mapToDouble(Movie::getRating).average();
            if (avg.isPresent()){
                System.out.println("Avg: " + avg.getAsDouble());
            }
            else{
                System.out.println("Avg: 0");
            }

            break;
        case 5:
            System.out.println("5.");

            List<String> tags = List.of("java", "api", "kolekce", "lambda", "map");

            List<String> tags2 = tags.stream().filter((s) -> s.length() > 4).collect(Collectors.toList());
            System.out.println("Slova: " + tags2.toString());
            break;
    }
}
