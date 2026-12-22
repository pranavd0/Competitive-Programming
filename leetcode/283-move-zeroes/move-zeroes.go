func moveZeroes(nums []int)  {
    var l int = 0
    var r int = 0

    for r < len(nums) || l < len(nums) {
        if r == len(nums) {
            nums[l] = 0
            l++
        } else {
            if nums[r]!= 0 {
                nums[l] = nums[r]
                l++
            }
            r++
        }
    }
    
}
