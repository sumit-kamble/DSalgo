#include <bits/stdc++.h>
using namespace std;

struct Node{
	Node *links[26];
	bool fl = false;

	bool containKey(char ch){
		return (links[ch - 'a'] != NULL);
	}

	Node *get(char ch){
		return links[ch - 'a'];
	}

	void put(char ch, Node *node){
		links[ch - 'a'] = node;
	}

	void setEnd(){
		fl = true;
	}

	bool isEnd(){
		return fl;
	}

};

class Trie{
private: Node *root;
public:
	Trie(){
		Node *root = new Node();
	}

	void insert(string word){
		Node *node = root;
	   for(int i = 0; i < word.size(); i++){
		if(!node -> containKey(word[i])){
			node -> put(word[i], new Node());
		}
		node = node -> get(word[i]);
	   }
	   node -> setEnd();
	}

	bool checkIfAllPrefixExits(string word){
		Node *node = root;

		bool fl = true;
		for(int i = 0; i < word.size(); i++){
			if(node -> containKey(word[i])){
				node = node -> get(word[i]);
				fl = fl & node -> isEnd();
			}
			else{
				return false;
			}
		}
		return true;
	}
	
};


int main(){
	int n = 5;
	vector <string> strs = {"n", "ni", "ninj", "ninja", "ninga"};

	Trie trie;
	for(auto &it : strs){
		trie.insert(it);
	}

	string longst = "";
	for(auto &it : strs){
		if(trie.checkIfAllPrefixExits(it)){
			if(it.length() > longst.length()){
				longst = it;
			}
		}else if(it.size() == longst.size() && it < longst){
			longst = it;
		}
	}
	if(longst == "") cout << "None" << endl;
	else cout << longst << endl;
    
	return 0;
}