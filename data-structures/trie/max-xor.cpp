// Q. Maximum XOR of Two Numbers in an Array
/* 
Given an integer array nums, return the maximum result of nums[i] XOR nums[j], where 0 <= i <= j < n.

Constraints:
       1 <= nums.length <= 2 * 10^5
       0 <= nums[i] <= 2^31 - 1 

Input: nums = [3,10,5,25,2,8]
       Output: 28

Input: nums = [14,70,53,83,49,91,36,80,92,51,66,70]
       Output: 127
*/

#include <bits/stdc++.h>
using namespace std;

struct Node{
    Node *links[2];
    
    bool containskey(int bit){
        return (links[bit] != NULL);
    }
    
    Node *get(int bit){
        return links[bit];
    }
    
    void put(int bit, Node *node){
        links[bit] = node;
    }
};

class Trie{
private: Node *root;
    
public:
    Trie(){
        root = new Node();
    }
    
    void insert(int num){
        Node *node = root;
        for(int i = 31; i >= 0; i--){
            int bit = (num >> i) & 1;
            if(!node -> containskey(bit)){
                node -> put(bit, new Node());
            }
            node = node -> get(bit);
        }
    }
    
    int getMax(int num){
        Node *node = root;
        int maxx = 0;
        
        for(int i = 31; i >= 0; i--){
            int bit = (num >> i) & 1;
            if(node -> containskey(1 - bit)){
                maxx = maxx | (1 << i);
                node = node -> get(1 - bit);
            }else{
                node = node -> get(bit);
            }
        }
        return maxx;
    }
    
};
 
int findMaximumXOR(vector<int>& nums) {
    Trie trie;
    for(auto &it : nums) trie.insert(it);
    int maxi = 0;
    for(auto &it : nums){
         maxi = max(maxi, trie.getMax(it));
    }
    return maxi;    
}

int main(){
	vector<int> nums = {3,10,5,25,2,8};
	cout << findMaximumXOR(nums) << '\n'; // Output: 28
}
