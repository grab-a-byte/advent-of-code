use std::fs;

pub mod day_01;
pub mod day_02;
pub mod day_03;
pub mod day_04;
pub mod day_05;
pub mod day_06;

fn main() {
    // println!("{}", std::env::current_dir().unwrap().display());
    // let input1 = fs::read_to_string("./inputs/day_01.txt").unwrap();
    // let answer1 = day_01::day_one_part_one(input1.clone());
    // let answer1_2 = day_01::day_one_part_two(input1.clone());
    // println!("{}", answer1);
    // println!("{}", answer1_2);

    // let input2 = fs::read_to_string("./inputs/day_02.txt").unwrap();
    // let answer1 = day_02::day_two_part_one(input2.as_str());
    // let answer1_2 = day_02::day_two_part_two(input2.as_str());
    // println!("{}", answer1);
    // println!("{}", answer1_2);
    //
    // let input3 = fs::read_to_string("./inputs/day_03.txt").unwrap();
    // let answer3 = day_03::day_three_part_one(input3.as_str());
    // let answer3_2 = day_03::day_three_part_two(input3.as_str());
    // println!("{}", answer3);
    // println!("{}", answer3_2);
    //
    // let input4 = fs::read_to_string("./inputs/day_04.txt").unwrap();
    // let answer4 = day_04::day_four_part_one(input4.as_str());
    // let answer4_2 = day_04::day_four_part_two(input4.as_str());
    // println!("{}", answer4);
    // println!("{}", answer4_2);
    //
    // let input5 = fs::read_to_string("./inputs/day_05.txt").unwrap();
    // let answer5 = day_05::day_five_part_one(input5.as_str());
    // let answer5_2 = day_05::day_five_part_two(input5.as_str());
    // println!("{}", answer5);
    // println!("{}", answer5_2);

    let input6 = fs::read_to_string("./inputs/day_06.txt").unwrap();
    let answer6 = day_06::day_six_part_one(input6.as_str());
    // let answer6_2 = day_06::day_six_part_two(input6.as_str());
    println!("{}", answer6);
    // println!("{}", answer6_2);
}
