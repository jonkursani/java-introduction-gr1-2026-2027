void main() {
    // 1. menuja
    IO.println("1. Qyteti");
    IO.println("2. Malore");
    IO.println("3. Elektrike");
    IO.println("4. Tandem"); // ndryshimi
    var type = Integer.parseInt(IO.readln("Biçikleta (1-4): ")); // ndryshimi
    // 2. çmimi për orë: switch që jep vlerë
    var rate = switch (type) {
        case 1 -> 2.0;
        case 2 -> 3.5;
        case 3 -> 5.0;
        case 4 -> 6.0; // ndryshimi
//        default -> 0.0;
    };
    if (rate == 0.0) {
        IO.println("Biçikletë e panjohur.");
    } else {
        // 3. orët: nga 1 deri në 8
        var hours = Integer.parseInt(IO.readln("Orët (1-8): "));
        if (hours < 1 || hours > 8) {
            IO.println("Vetëm 1 deri në 8 orë.");
        } else {
            var total = rate * hours;

            // Ndryshimi
            // type == 3 biciklete elektrike
            if (type == 3 && hours > 4) {
                total += 3;
//                total = total + 3;
                IO.println("Bateri shtesë: +3 €");
            }

            // 4. kodi i zbritjes: CACTTUS jep 10 %
            var typedCode = IO.readln("Kodi i zbritjes: ");
            var code = typedCode.trim().toUpperCase();
//            if (code.equals("CACTTUS")) {
//                total = total * 0.9;
//            }

            // Sfida
            var ratio = switch (code) {
                case "CACTTUS" -> 0.9;
                case "STUDENT" -> 0.8;
                default -> 1.0;
            };

            total = total * ratio;


            // 5. totali dhe mesazhi
            System.out.printf("Për të paguar: %.2f €%n", total);
            var message = total > 20 ? "Merrni ujë me vete!" : "Udhëtim të mbarë!";
            IO.println(message);
        }
    }
}