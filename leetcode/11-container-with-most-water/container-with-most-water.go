func maxArea(height []int) int {
    var l int = 0
    var r int = len(height)-1
    var Max int = 0

    for l<r {
        var Area int = (min(height[r],height[l]))*(r-l)

        Max = max(Max,Area)

        if height[r]>height[l] {
            l++
        } else {
            r--
        }
    }

    return Max
}
