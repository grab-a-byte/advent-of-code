import 'package:dart/day_04.dart';
import 'package:test/test.dart';

void main() {
  test("Day four part one", () {
    final testInput = '''rgbrgbrgbr
?rv
o??v???y
??bg?v??
??b?????
???''';

    final result = partOne(testInput);
    expect(result, 16);
  });

  test("Day four part 2", () {
    final testInput = '''rro??
?g
?g???
??r?????
??g?
??
yy?v?o
???v
b?g??
?y??v?or
????r?o
??
?????
?r??v?r''';

    final result = partTwo(testInput);
    expect(result, 16);
  });

  group('BarcodeSolver Tests', () {
    test('should return 3 for rgbrgbrgbr', () {
      const barcode = "rgbrgbrgbr";
      final result = solveBarcode(barcode);
      expect(result, equals(3));
    });

    test('should return 2 for ?rv', () {
      const barcode = "?rv"; // Base must be 'vr'
      final result = solveBarcode(barcode);
      expect(result, equals(2));
    });

    test('should return 5 for o??v???y', () {
      const barcode = "o??v???y"; // Base is inferred, L=5 needed
      final result = solveBarcode(barcode);
      expect(result, equals(5));
    });

    test('should return 4 for ??bg?v??', () {
      const barcode = "??bg?v??"; // L=4 works, bases are consistent
      final result = solveBarcode(barcode);
      expect(result, equals(4));
    });

    test('should return 1 for ??b?????', () {
      const barcode = "??b?????"; // Base 'b' matches the known position and allows all subsequent '?'
      final result = solveBarcode(barcode);
      expect(result, equals(1));
    });

    test('should return 1 for ???', () {
      const barcode = "???";
      final result = solveBarcode(barcode);
      expect(result, equals(1));
    });
  });
}
