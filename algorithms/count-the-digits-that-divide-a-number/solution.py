class Solution(object):
    def judgeCircle(self, moves):
        """
        :type moves: str
        :rtype: bool
        """
        count_U = moves.count("U") or 0
        count_D = moves.count("D") or 0
        count_L = moves.count("L") or 0
        count_R = moves.count("R") or 0
        return count_U == count_D and count_L == count_R