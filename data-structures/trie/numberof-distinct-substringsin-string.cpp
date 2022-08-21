#include <bits/stdc++.h>
using namespace std;


struct Node{
	Node *links[26];
    
    bool containkey(char ch){
    	return (links[ch - 'a'] != NULL);
    }

    Node *get(char ch){
    	return links[ch - 'a'];
    }

    void put(char ch, Node *node){
    	links[ch - 'a'] = node;
    }


};

int countdistinctsubstrings(string s){
	Node *root = new Node();
	int cnt = 0;
	for(int i = 0; i < s.size(); i++){
        Node *node = root;
		for(int j = i; j < s.size(); j++){

		    if(!node -> containkey(s[i])){
               node -> put(s[i], new Node());
               cnt++;
		    }

		    node = node -> get(s[i]);
	    }
	}

	return cnt + 1;
}
int main(){
    
    string str1 = "abab"; 
    cout << "Number of distinct substrings is " << countdistinctsubstrings(str1) << endl;
    // output = 8
}