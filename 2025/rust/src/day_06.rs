use core::panic;
use std::ops::IndexMut;

pub fn day_six_part_one(input: &str) -> u128 {
    let lines : Vec<&str> = input.split("\n").take_while(|l| !l.is_empty()).collect();
    let numbers = &lines[..lines.len()-1];
    let operands: Vec<&str> = lines[lines.len()-1].split_whitespace().collect();

    let parsed_numbers : Vec<Vec<_>> = numbers
        .iter()
        .map(|l| l.split_whitespace().map(|n| n.trim().parse::<u128>().unwrap()).collect())
        .collect();

    let result: u128 = operands.iter().enumerate().map(|(i, &o)|{
        match o {
            "+" => parsed_numbers.iter().map(|n| n[i]).sum(),
            "*" => parsed_numbers.iter().map(|n| n[i]).product(),
            _ => 0
        }
    }).sum();

    result
}


pub fn day_six_part_two(input: &str) -> u128 {
    let lines : Vec<&str> = input.split("\n").take_while(|l| !l.is_empty()).collect();
    let numbers = &lines[..lines.len()-1];
    let operands: Vec<&str> = lines[lines.len()-1].split_whitespace().collect();


    let max_len = numbers.iter().map(|l| l.len()).max().unwrap();
    let mut transposed: Vec<Vec<char>> = vec![Vec::new(); max_len];

    for &line in numbers.iter() {
        for (idx, c) in line.chars().enumerate(){

            if line.contains("314") {
                print!("STOP");
            }
            transposed[idx].push(c);
        }
    }

    let mut result = 0;
    let mut splits = transposed.split(|v| v.iter().collect::<String>().trim().is_empty());

    for (idx, &op) in operands.iter().enumerate() {
        let values = splits.nth(idx).unwrap();
        let values = values.iter().map(|v| v.iter().collect::<String>().trim().parse::<u128>().unwrap());
        result += match op {
            "+" => values.sum(),
            "*" => values.product(),
            _ => 0
        };
    }

    result
}

#[cfg(test)]
mod test {
    use super::*;

    const TEST_INPUT: &str = "123 328  51 64
 45 64  387 23
  6 98  215 314
*   +   *   +
";

    #[test]
    fn part_one_test(){
        let result = day_six_part_one(TEST_INPUT);
        assert_eq!(4277556, result);
    }

    #[test]
    fn part_two_test(){
        let result = day_six_part_two(TEST_INPUT);
        assert_eq!(3263827, result);
    }
}